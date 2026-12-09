package objektuak.POO_1_ordenagailu_osagaiak;

    public class Ordenagailua {
        private String marka, modeloa;
        private Prozesadorea prozesadorea;

        Ordenagailua(String marka, String modeloa,Prozesadorea p ){
            aldatuProzesadorea(p);
            setMarka(marka);
            setModeloa(modeloa);
        }
        public void aldatuProzesadorea(Prozesadorea p){
            this.prozesadorea=p;
        }
        public Prozesadorea getProzesadorea(){
            return prozesadorea;
        }
        public void setMarka(String marka){
            this.marka=marka;
        }
        public void setModeloa(String modeloa){
            this.modeloa=modeloa;
        }
        public String getMarka(){
            return marka;
        }
        public String getModeloa(){
            return modeloa;
        }
        public void informazioaErakutsi(){
            System.out.println("Ordenagailuaren marka: "+getMarka());
            System.out.println("Ordenagailuaren modeloa: "+getModeloa());
            System.out.println("Ordenagailaren prozesadorea: "+getProzesadorea());
            System.out.println("Prozesadorearen marka: "+getProzesadorea().getMarka());
            System.out.println("Prozesadorearen modeloa: "+getProzesadorea().getModeloa());
            System.out.println("Prozesadorearen nukleo kopurua: "+getProzesadorea().getNukleoak());
         
        }

    }


