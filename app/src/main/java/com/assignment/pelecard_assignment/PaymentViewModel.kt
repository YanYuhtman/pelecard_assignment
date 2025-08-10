package com.assignment.pelecard_assignment

import android.graphics.Bitmap
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

enum class CurrencyType{
    USD,
    ILS
}
class PaymentViewModel : ViewModel(){

    val paymentNums = (1..12).toList()

    var amount: Double = 0.0
    var currencyType: CurrencyType = CurrencyType.USD
    var payments: Int = 1

    var signatureEnabled: MutableLiveData<Boolean> = MutableLiveData(true)
    var paymentsEnabled: MutableLiveData<Boolean> = MutableLiveData(true)
    var currencyEnabled: MutableLiveData<Boolean> = MutableLiveData(true)

    var signature: Bitmap? = null

}