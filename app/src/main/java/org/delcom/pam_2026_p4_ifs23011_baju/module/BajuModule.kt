package org.delcom.pam_p4_ifs23011.module // Sesuaikan package-nya jika merah

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.delcom.pam_p4_ifs23011.network.baju.service.BajuAppContainer
import org.delcom.pam_p4_ifs23011.network.baju.service.IBajuAppContainer
import org.delcom.pam_p4_ifs23011.network.baju.service.IBajuRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object BajuModule {

    @Provides
    @Singleton
    fun provideBajuContainer(): IBajuAppContainer {
        return BajuAppContainer() // Pastikan kelas BajuAppContainer ada
    }

    @Provides
    @Singleton
    fun provideBajuRepository(container: IBajuAppContainer): IBajuRepository {
        return container.bajuRepository
    }
}