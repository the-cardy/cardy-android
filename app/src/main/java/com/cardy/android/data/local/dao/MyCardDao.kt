package com.cardy.android.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import com.cardy.android.data.local.entity.MyCardEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MyCardDao {

    // 내 카드 실시간 조회
    @Query("SELECT * FROM my_cards ORDER BY created_at ASC, rowid ASC")
    fun observeMyCards(): Flow<List<MyCardEntity>>

    // 내 카드 한 번 조회
    @Query("SELECT * FROM my_cards ORDER BY created_at ASC, rowid ASC")
    suspend fun getMyCards(): List<MyCardEntity>

    // 카드 등록
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMyCard(entity: MyCardEntity): Long

    // 카드 삭제
    @Query("DELETE FROM my_cards WHERE card_id = :cardId")
    suspend fun deleteMyCard(cardId: String)
}
