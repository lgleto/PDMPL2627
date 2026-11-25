package upca.example.mynews

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import upca.example.mynews.helpers.AppDatabase
import upca.example.mynews.models.ArticleDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideContext(@ApplicationContext context: Context): Context {
        return context
    }

    @Provides
    @Singleton
    fun client() = OkHttpClient()

    @Provides
    @Singleton
    fun articleDao(@ApplicationContext context: Context) : ArticleDao? {
        return AppDatabase.getInstance(context)?.articleDao()
    }


}