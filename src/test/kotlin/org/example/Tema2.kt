package org.example

fun main() {
    //text exemplu generat de AI:
    val textEbook = """
        Capitolul 1: Inceputul
        
        
        A fost    odata      ca   niciodata un     programator 
        care   incerca   sa citeasca un        fisier text.
        
        
            12    
            
        Din pacate, textul    era plin de      spatii goale 
        si randuri libere aruncate        la intamplare pe ecran.
        
        
            13    
            
        Aceasta este o problema comuna cand convertesti 
        un fisier PDF in format TXT.  Dar cu ajutorul 
        expresiilor regulate, totul se rezolva foarte rapid.
        
        
            14    
            
        Sfarsitul primului capitol este acum curat si 
        usor de citit de catre oricine.
    """

    println("=== TEXT ORIGINAL ===")
    println(textEbook)
    println("-".repeat(50))

    var textProcesat = textEbook

    val regexSpatii = Regex("[ \\t]{2,}")
    textProcesat = regexSpatii.replace(textProcesat, " ")

    val regexLiniiNoi = Regex("\\n{2,}")
    textProcesat = regexLiniiNoi.replace(textProcesat, "\n")

    val regexNumarPagina = Regex("\\n\\s*\\d+\\s*\\n")
    textProcesat = regexNumarPagina.replace(textProcesat, "\n")

    println("\n=== TEXT PROCESAT (CURATAT) ===")
    println(textProcesat)
}
