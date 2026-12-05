package com.adham.weatherSdk.data.local.daos

import androidx.room.Dao
import com.github.adhamkhwaldeh.commonorm.dao.BaseDao as CommonBaseDao

/** Compatibility interface for callers using the original WeatherSDK package. */
@Dao
interface BaseDao<T> : CommonBaseDao<T>
