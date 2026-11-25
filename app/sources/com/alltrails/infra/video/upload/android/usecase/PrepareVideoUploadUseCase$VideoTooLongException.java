package com.alltrails.infra.video.upload.android.usecase;

import defpackage.u;
import defpackage.wh20;
import defpackage.wu9;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"com/alltrails/infra/video/upload/android/usecase/PrepareVideoUploadUseCase$VideoTooLongException", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "infra-video-upload-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PrepareVideoUploadUseCase$VideoTooLongException extends IllegalStateException {
    public final wh20 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrepareVideoUploadUseCase$VideoTooLongException(wh20 wh20Var, long j) {
        super(u.k("Video runs ", wu9.r(wh20Var.a), ", over the ", wu9.r(j), " limit"));
        wh20Var.getClass();
        this.b = wh20Var;
    }
}
