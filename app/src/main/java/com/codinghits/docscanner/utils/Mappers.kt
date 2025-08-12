package com.codinghits.docscanner.utils

import com.codinghits.docscanner.model.PdfModel
import com.codinghits.docscanner.room.entity.PdfEntity

fun PdfEntity.toDomain() = PdfModel(
    id = id,
    name = name, size = size, lastModifiedTime = lastModifiedTime
)

fun PdfModel.toEntity() = PdfEntity(
    id = id,
    name = name, size = size, lastModifiedTime = lastModifiedTime
)