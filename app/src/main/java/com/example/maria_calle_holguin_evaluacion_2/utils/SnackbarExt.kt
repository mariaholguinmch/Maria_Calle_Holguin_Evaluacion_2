package com.example.maria_calle_holguin_evaluacion_2.utils

import android.content.Context
import android.view.View
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar

fun showSnack(root: View, message: String, onConfirm: () -> Unit) {
    val snack = Snackbar.make(root, message, Snackbar.LENGTH_LONG)
    snack.setAction("Deshacer") { /* no borrar */ }
    snack.addCallback(object : Snackbar.Callback() {
        override fun onDismissed(transientBottomBar: Snackbar?, event: Int) {
            if (event != Snackbar.Callback.DISMISS_EVENT_ACTION) {
                onConfirm()
            }
        }
    })
    snack.show()
}

fun showToast(ctx: Context, msg: String) =
    Toast.makeText(ctx, msg, Toast.LENGTH_SHORT).show()
