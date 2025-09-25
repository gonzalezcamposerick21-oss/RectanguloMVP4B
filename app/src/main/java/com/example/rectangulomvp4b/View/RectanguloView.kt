package com.example.rectangulomvp4b.View

import com.example.rectangulomvp4b.Coontract.RectanguloContract

class RectanguloView: RectanguloContract.RectanguloView {

    private lateinit var presenter: RectanguloContract.RectanguloPresenter

    fun setPresenter(presentador: RectanguloContract.RectanguloPresenter){
        presenter = presentador
    }

    fun inicio(){
        println("--- Calculadora de Rectángulos y Cuadrados ---")
        println("Captura el lado 1...")
        val l1 = readln().toFloat()
        println("Captura el lado 2...")
        val l2 = readln().toFloat()
        println("Captura el lado 3...")
        val l3 = readln().toFloat()
        println("Captura el lado 4...")
        val l4 = readln().toFloat()

        println("... Menú de opciones ...")
        println("[1] Calcular Área...")
        println("[2] Calcular Perímetro...")
        println("[3] Salir")
        val op: String = readln()

        when(op){
            "1" -> presenter.CalcularArea(l1, l2, l3, l4)
            "2" -> presenter.CalcularPerimetro(l1, l2, l3, l4)
            "3" -> return
        }
    }
    override fun ShowArea(area: Float) {
        println("El área es : ${area} m2")
    }

    override fun ShowPerimetro(perimetro: Float) {
        println("El perímetro es : ${perimetro}")
    }

    override fun ShowError() {
        println("Los lados capturados no forman un rectángulo")
    }
}