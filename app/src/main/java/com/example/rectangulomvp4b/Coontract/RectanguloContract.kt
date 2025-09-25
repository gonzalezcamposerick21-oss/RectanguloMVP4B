package com.example.rectangulomvp4b.Coontract

interface RectanguloContract {

    interface RectanguloView{
        fun ShowArea(area: Float)
        fun ShowPerimetro(perimetro: Float)
        fun ShowError()
    }

    interface RetanguloModel{
        fun CalcularArea(lado1: Float,lado2: Float,lado3: Float, lado4: Float): Float
        fun CalcularPerimetro(lado1: Float,lado2: Float,lado3: Float): Float
        fun ValidarRectangulo(lado1: Float,lado2: Float,lado3: Float, lado4: Float): String
    }
    interface RectanguloPresenter{
        fun CalcularArea(lado1: Float,lado2: Float,lado3: Float, lado4: Float)
        fun CalcularPerimetro(lado1: Float,lado2: Float,lado3: Float, lado4: Float)
    }
}
