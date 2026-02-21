package org.delcom.pam_2026_p3_ifs23048_olahraga.helper

class ConstHelper {

    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Sports(path = "sports"),
        SportDetail(path = "sports/{id}")
    }

}