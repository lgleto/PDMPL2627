package upca.example.mynews.ui.home.articledetail

import android.provider.Settings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import upca.example.mynews.R
import upca.example.mynews.helpers.AppDatabase
import upca.example.mynews.models.Article
import upca.example.mynews.ui.home.ArticlesViewModel
import upca.example.mynews.ui.theme.MyNewsTheme


@Composable
fun ArticleDetailView(
    modifier: Modifier = Modifier,
    url : String?,
){

    val viewModel : ArticleDetailViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(url) {
        viewModel.checkFavorite(url!!)
    }

    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.BottomEnd
    ) {
        AndroidView(
            modifier = Modifier
                .fillMaxSize(),
            factory = { context ->
                WebView(context).apply {
                    settings.javaScriptEnabled = true
                    webViewClient = WebViewClient()
                    settings.loadWithOverviewMode = true
                    settings.useWideViewPort = true
                    settings.setSupportZoom(true)
                    settings.builtInZoomControls = true
                }
            },
            update = { webView ->
                webView.loadUrl(url?:"")
            }
        )
        Button(
            onClick = {
                viewModel.toggleFavorite()
            },
            modifier = Modifier.padding(16.dp)
        ){
            Icon(
                painter = painterResource(
                    if (uiState.isFavorite)
                        R.drawable.baseline_favorite_24
                    else
                        R.drawable.outline_favorite_24
                ),
                contentDescription = "toggle favorite"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArticleDetailViewPreview() {
    MyNewsTheme {
        ArticleDetailView(
            url = "https://ipca.pt"
        )
    }
}
