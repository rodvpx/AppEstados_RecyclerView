package com.example.recyclerestados

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Estados(
    val nome: String,
    val img: Int,
    val capital: String,
    val populacao: Long,
    val regiao: String
) : Parcelable {

    object EstadosData {
        fun getEstados(): List<Estados> {
            return listOf(
                Estados("Acre", R.drawable.ac, "Rio Branco", 881935, "Norte"),
                Estados("Alagoas", R.drawable.al, "Maceió", 3337357, "Nordeste"),
                Estados("Amapá", R.drawable.ap, "Macapá", 845731, "Norte"),
                Estados("Amazonas", R.drawable.am, "Manaus", 4144597, "Norte"),
                Estados("Bahia", R.drawable.ba, "Salvador", 14873064, "Nordeste"),
                Estados("Ceará", R.drawable.ce, "Fortaleza", 9132078, "Nordeste"),
                Estados("Distrito Federal", R.drawable.df, "Brasília", 3015268, "Centro-Oeste"),
                Estados("Espírito Santo", R.drawable.es, "Vitória", 4018650, "Sudeste"),
                Estados("Goiás", R.drawable.go, "Goiânia", 7018354, "Centro-Oeste"),
                Estados("Maranhão", R.drawable.ma, "São Luís", 7075181, "Nordeste"),
                Estados("Mato Grosso", R.drawable.mt, "Cuiabá", 3484466, "Centro-Oeste"),
                Estados("Mato Grosso do Sul", R.drawable.ms, "Campo Grande", 2778986, "Centro-Oeste"),
                Estados("Minas Gerais", R.drawable.mg, "Belo Horizonte", 21168791, "Sudeste"),
                Estados("Pará", R.drawable.pa, "Belém", 8602865, "Norte"),
                Estados("Paraíba", R.drawable.pb, "João Pessoa", 4018127, "Nordeste"),
                Estados("Paraná", R.drawable.pr, "Curitiba", 11433957, "Sul"),
                Estados("Pernambuco", R.drawable.pe, "Recife", 9557071, "Nordeste"),
                Estados("Piauí", R.drawable.pi, "Teresina", 3273227, "Nordeste"),
                Estados("Rio de Janeiro", R.drawable.rj, "Rio de Janeiro", 17264943, "Sudeste"),
                Estados("Rio Grande do Norte", R.drawable.rn, "Natal", 3506853, "Nordeste"),
                Estados("Rio Grande do Sul", R.drawable.rs, "Porto Alegre", 11377239, "Sul"),
                Estados("Rondônia", R.drawable.ro, "Porto Velho", 1777225, "Norte"),
                Estados("Roraima", R.drawable.rr, "Boa Vista", 605761, "Norte"),
                Estados("Santa Catarina", R.drawable.sc, "Florianópolis", 7164788, "Sul"),
                Estados("São Paulo", R.drawable.sp, "São Paulo", 45919049, "Sudeste"),
                Estados("Sergipe", R.drawable.se, "Aracaju", 2298696, "Nordeste"),
                Estados("Tocantins", R.drawable.to, "Palmas", 1572866, "Norte")
            )
        }
    }
}