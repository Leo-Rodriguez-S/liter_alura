package com.aluracursos.literalura.model;

public enum Idioma {
    EN ("en", new String[]{"ingles", "english", "ing", "en"}),
    ES ("es", new String[]{"espanol", "español", "spanish", "esp", "es"}),
    FR ("fr", new String[]{"frances", "francés", "french", "fr"}),
    DE ("de", new String[]{"aleman", "alemán", "german", "deutsch", "de"}),
    IT ("it", new String[]{"italiano", "italian", "it"}),
    PT ("pt", new String[]{"portugues", "portugués", "portuguese", "pt"}),
    RU ("ru", new String[]{"ruso", "russian", "ru"}),
    ZH ("zh", new String[]{"chino", "chinese", "mandarin", "zh"}),
    JA ("ja", new String[]{"japones", "japonés", "japanese", "ja"}),
    KO ("ko", new String[]{"coreano", "korean", "ko"}),
    AR ("ar", new String[]{"arabe", "árabe", "arabic", "ar"}),
    HI ("hi", new String[]{"hindi", "hi"}),
    BN ("bn", new String[]{"bengali", "bengalí", "bn"}),
    PA ("pa", new String[]{"punjabi", "panyabi", "panyabí", "pa"}),
    UR ("ur", new String[]{"urdu", "ur"}),
    TR ("tr", new String[]{"turco", "turkish", "tr"}),
    NL ("nl", new String[]{"neerlandes", "neerlandés", "dutch", "holandes", "holandés", "nl"}),
    SV ("sv", new String[]{"sueco", "swedish", "sv"}),
    NO ("no", new String[]{"noruego", "norwegian", "no"}),
    DA ("da", new String[]{"danes", "danés", "danish", "da"}),
    FI ("fi", new String[]{"finlandes", "finlandés", "finnish", "fi"}),
    PL ("pl", new String[]{"polaco", "polish", "pl"}),
    CS ("cs", new String[]{"checo", "czech", "cs"}),
    HU ("hu", new String[]{"hungaro", "húngaro", "hungarian", "hu"}),
    RO ("ro", new String[]{"rumano", "romanian", "ro"}),
    EL ("el", new String[]{"griego", "greek", "el"}),
    HE ("he", new String[]{"hebreo", "hebrew", "he"}),
    TH ("th", new String[]{"tailandes", "tailandés", "thai", "th"}),
    VI ("vi", new String[]{"vietnamita", "vietnamese", "vi"}),
    ID ("id", new String[]{"indonesio", "indonesian", "bahasa", "id"});

    private String idiomaGutendex;
    private String[] coleccionIdiomasUsuario;

    Idioma(String idiomaGutendex, String[] coleccionIdiomasUsuario) {
        this.idiomaGutendex = idiomaGutendex;
        this.coleccionIdiomasUsuario = coleccionIdiomasUsuario;
    }

    public static Idioma fromGutendex(String texto){
        for(Idioma i : Idioma.values()){
            if(i.idiomaGutendex.equals(texto)){
                return i;
            }
        }
        throw new IllegalArgumentException();
    }

    public static Idioma fromUsuario(String texto){
        String busqueda =  texto.toLowerCase();
        for(Idioma i : Idioma.values()){
            for(String s : i.coleccionIdiomasUsuario){
                if (s.equalsIgnoreCase(busqueda)){
                    return i;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}

