package com.example.data.writing

import com.example.data.model.IeltsTrack
import com.example.data.model.WritingPrompt

object IeltsWritingCatalog {
    val academicTasks: List<WritingPrompt> by lazy { AcademicWritingTasks }
    val generalTasks: List<WritingPrompt> by lazy { GeneralWritingTasks }

    fun tasksForTrack(track: IeltsTrack): List<WritingPrompt> = when (track) {
        IeltsTrack.ACADEMIC -> academicTasks
        IeltsTrack.GENERAL_TRAINING -> generalTasks
    }
}
