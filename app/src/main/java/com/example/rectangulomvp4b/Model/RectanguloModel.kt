package com.example.rectangulomvp4b.Model

import com.example.rectangulomvp4b.Coontract.RectanguloContract
import kotlin.math.sqrt

class RectanguloModel: RectanguloContract.RetanguloModel{
    override fun CalcularArea(
        lado1: Float,
        lado2: Float,
        lado3: Float,
        lado4: Float
    ): Float {
        val area: Float = lado1 * lado2
        return area
    }

    override fun CalcularPerimetro(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ): Float {
        return lado1+lado2+lado3
    }

    override fun ValidarRectangulo(
        lado1: Float,
        lado2: Float,
        lado3: Float,
        lado4: Float
    ): String {
        return if (lado1 == lado2 && lado2 == lado3 && lado3 == lado4) {
            "Cuadrado"
        } else {
            "Rectángulo"
        }
    }


}