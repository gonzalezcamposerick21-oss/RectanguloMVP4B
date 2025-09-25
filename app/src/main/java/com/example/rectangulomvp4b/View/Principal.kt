package com.example.rectangulomvp4b.View

import com.example.rectangulomvp4b.Coontract.RectanguloContract
import com.example.rectangulomvp4b.Presenter.RectanguloPresenter

fun Main(){
    var objeto= RectanguloView()
    var presentador= RectanguloPresenter(objeto)
    objeto.setPresenter(presentador)
    println("Punto de entrada...")
    objeto.inicio()
}