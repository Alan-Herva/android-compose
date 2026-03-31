package id.ac.pnm.potterheadcompose.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity("characters")
data class Character(

	@field:SerializedName("image")
	val image: String? = null,

	@field:SerializedName("birthdate")
	val birthdate: String? = null,

//	@field:SerializedName("children")
//	val children: List<String?>? = null,

	@field:SerializedName("nickname")
	val nickname: String? = null,

	@field:SerializedName("fullName")
	val fullName: String? = null,

	@PrimaryKey
	@field:SerializedName("index")
	val index: Int = 0,

	@ColumnInfo("hogwarts_house")
	@field:SerializedName("hogwartsHouse")
	val hogwartsHouse: String? = null,

	@field:SerializedName("interpretedBy")
	val interpretedBy: String? = null
)
