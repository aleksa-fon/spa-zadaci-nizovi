public class Nizovi {
    //1. ZADATAK: Napiši funkciju za ispis niza
    public void ispisiNiz(int[] niz){
        if (niz == null || niz.length == 0) throw new RuntimeException("Niz ne sme biti null i prazan");
        for (int i = 0;  i<niz.length; i++){
            System.out.print(niz[i] + " ");
        }
        System.out.println();
    }

    //2. zadatak: Vrati prosek
    public double vratiProsek(int[] niz){
        if (niz.length==0 || niz==null) throw new RuntimeException("Niz ne sme da bude null ili prazan");
        int zbir=0;
        for (int i = 0; i<niz.length; i++){
            zbir += niz[i];
        }
        return (double) zbir / niz.length;
    }

    //3. zadatak: Napiši funkciju koja vraća najmanji element
    public int vratiNajmanji(int[] niz){
        if (niz.length==0 || niz==null) throw new RuntimeException("Niz ne sme da bude null ili prazan");
        int najmanji = Integer.MAX_VALUE;
        for (int i = 0; i < niz.length; i++){
            if (niz[i]<najmanji) najmanji = niz[i];
        }
        return najmanji;
    }

    //4. zadatak: Vrati indeks najveceg
    public int vratiIndeksNajveceg(int[] niz){
        if (niz.length==0 || niz==null) throw new RuntimeException("Niz ne sme da bude null ili prazan");
        int najveci = Integer.MIN_VALUE;
        int indeksNajveceg = 0;
        for (int i = 0; i<niz.length; i++){
            if (najveci<niz[i]){
                najveci = niz[i];
                indeksNajveceg = i;
            }
        }
        return indeksNajveceg;
    }

    //5. zadatak: Inverzija niza
    public void invertujNiz(int[] niz){
        for(int i = 0; i<niz.length/2; i++){
            int pom = niz[i];
            niz[i] = niz[niz.length-i-1];
            niz[niz.length-i-1] = pom;
        }
    }

    //6. zadatak: sortiranje u rastućem porteku
    public void sortirajRastuce(int[] niz){
        for(int i = 0; i<niz.length-1; i++){
            for(int j = i+1; j<niz.length;j++){
                if(niz[i]>niz[j]){
                    int pom = niz[j];
                    niz[j] = niz[i];
                    niz[i] = pom;
                }
            }
        }
    }

    //7. zadatak: zbir tri najveća
    public int zbirTriNajveca(int[] niz){
        if (niz.length==3){
            return niz[0]+niz[1]+niz[2];
        }
        int e1 = Integer.MIN_VALUE, e2=Integer.MIN_VALUE, e3= Integer.MIN_VALUE;
        for (int i = 0; i <niz.length;i++){
            if (niz[i]>=e1){
                e3=e2;
                e2 = e1;
                e1 = niz[i];
            }
            else if (niz[i]>=e2){
                e3=e2;
                e2 = niz[i];
            } else if (niz[i]>=e3){
                e3 = niz[i];
            }
        }
        return e1+e2+e3;
    }

    //8. zadatak: prozivod tri najveća. Koristi se isti model sa stekom, smo u return ide e1*e2*e3

    //9. zadatak: traže se indeksi. Isti model kao sa e.

    //10. zadatak (ISPITNI ZADATAK): Svi negativni na početak, pozitivni na kraj. Više bodova u jednom prolazu
    public void negativniPozitivni(int[] niz){
        int indeksSaPocetka = 0;
        for (int i = 0; i < niz.length; i++){
            if (niz[i]<0){
                int pom = niz[i];
                niz[indeksSaPocetka++] = niz[i];
                niz[i] = pom;
            }
        }
    }
}

