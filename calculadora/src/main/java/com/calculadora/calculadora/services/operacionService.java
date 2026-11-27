package com.calculadora.calculadora.services;

import com.calculadora.calculadora.exceptions.divisionCeroException;
import com.calculadora.calculadora.exceptions.numeroFueraRangoException;
import com.calculadora.calculadora.exceptions.numeroNegativoException;
import com.calculadora.calculadora.exceptions.operacionInvalidaException;
import org.springframework.stereotype.Service;

@Service
public class operacionService {

    public Float calcular(String operacion, Float num1, Float num2){

        Float resultado = 0.f;

        if (operacion.equals("division") && num2 == 0){

            throw new divisionCeroException("No se puede dividir entre 0");
        }

        if(num1 < 0 || num2<0){
            throw new numeroNegativoException("Los numeros no pueden ser negativos");
        }

        if(num1 >100 || num2>100){
            throw  new numeroFueraRangoException("Numeros fuera de rango");
        }

        switch (operacion){

            case "suma":
                resultado = num1+num2;
                break;

            case "resta":
                resultado = num1-num2;
                break;

            case "multiplicacion":
                resultado=num1*num2;
                break;

            case "division":
                resultado = num1/num2;
                break;
            default:
                throw new operacionInvalidaException("No se ha seleccionado nigun tipo de opracion");
        }

         return resultado;
    }

}
