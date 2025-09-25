package com.example.rectangulomvp4b.Presenter

import com.example.rectangulomvp4b.Coontract.RectanguloContract
import com.example.rectangulomvp4b.Model.RectanguloModel

class RectanguloPresenter(private val vista: RectanguloContract.RectanguloView): RectanguloContract.RectanguloPresenter {

    private val modelo: RectanguloContract.RetanguloModel= RectanguloModel()


    override fun CalcularArea(
        lado1: Float,
        lado2: Float,
        lado3: Float,
        lado4: Float
    ) {
        if (modelo.ValidarRectangulo(lado1, lado2, lado3, lado4)) {
            val area = modelo.CalcularArea(lado1, lado2, lado3, lado4)
            vista.ShowArea(area)
        } else {
            vista.ShowError()
        }
    }

    override fun CalcularPerimetro(
        lado1: Float,
        lado2: Float,
        lado3: Float,
        lado4: Float
    ) {
        if (modelo.ValidarRectangulo(lado1, lado2, lado3, lado4)) {
            val perimetro = modelo.CalcularPerimetro(lado1, lado2, lado3, lado4)
            vista.ShowPerimetro(perimetro)
        } else {
            vista.ShowError()
        }
    }

}