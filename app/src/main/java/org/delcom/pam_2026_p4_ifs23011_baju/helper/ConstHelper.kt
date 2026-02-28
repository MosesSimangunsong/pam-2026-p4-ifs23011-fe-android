package org.delcom.pam_p4_ifs23011.helper

class ConstHelper {
    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),

        // Mengubah rute baju menjadi Baju
        Baju(path = "baju"),
        BajuAdd(path = "baju/add"),

        // Parameter id diubah menjadi bajuId
        BajuDetail(path = "baju/{bajuId}"),
        BajuEdit(path = "baju/{bajuId}/edit"),
    }
}