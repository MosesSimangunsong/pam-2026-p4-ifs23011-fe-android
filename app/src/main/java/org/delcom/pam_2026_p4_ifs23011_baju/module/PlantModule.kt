package org.delcom.pam_p4_ifs23011.module

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.delcom.pam_p4_ifs23011.network.baju.service.IBajuAppContainer
import org.delcom.pam_p4_ifs23011.network.baju.service.IBajuRepository
import org.delcom.pam_p4_ifs23011.network.baju.service.BajuAppContainer

@Module
@InstallIn(SingletonComponent::class)
object BajuModule {
    @Provides
    fun provideBajuContainer(): IBajuAppContainer {
        return BajuAppContainer()
    }

    @Provides
    fun provideBajuRepository(container: IBajuAppContainer): IBajuRepository {
        return container.bajuRepository
    }
}