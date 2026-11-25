package com.alltrails.infra.ui.bitmap.video;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/alltrails/infra/ui/bitmap/video/BitmapVideoException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "infra-ui-bitmap-video"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BitmapVideoException extends Exception {
    public final String b;

    public BitmapVideoException(String str) {
        super(str);
        this.b = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.b;
    }
}
