package com.codergm.foodcatalog.exception

import com.codergm.foodcatalog.model.bean.ErrorMessage

class RestaurantNotFond(val errorMessage: ErrorMessage) : RuntimeException(errorMessage.error) {
}