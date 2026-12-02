package objektuak.objetu9_termostatoa;

public class Termostatoa {
   private double tenperatura, tempMax, tempMin;
   private boolean piztuta;

    Termostatoa(double tempMax, double tempMin){
        this.tenperatura=20.0;
        this.piztuta=false;
        setTempMax(tempMax);
        setTempMin(tempMin);
    }
    public double getTenperatura(){
        return tenperatura;
    }
    public void setTempMax(double tempMax){
        this.tempMax=tempMax;
    }

    public void setTempMin(double tempMin){
        this.tempMin=tempMin;
    }
    public void igoTenperatura(double tempMax, double tenperaturaigo){
        if(getTenperatura()+tenperaturaigo>tempMax){
            System.out.println("Ezin duzu hainbeste igo tenperatura");
        }else{
            this.tenperatura=getTenperatura()+tenperaturaigo;
        }
    }
    public void jeitsiTenperatura(double tempMin, double tenperaturaigo){
        if(getTenperatura()-tenperaturaigo<tempMin){
            System.out.println("Ezin duzu hainbeste jeitsi tenperatura");
        }else{
            this.tenperatura=getTenperatura()-tenperaturaigo;
        }
    }
    public void piztu(){
        this.piztuta=true;
        System.out.println("Termostatoa piztu da.");
    }
    public void itzali(){
        this.piztuta=false;
        System.out.println("Termostatoa itzali da.");
    }
    public boolean getPiztuta(){
        return piztuta;
    }
}
