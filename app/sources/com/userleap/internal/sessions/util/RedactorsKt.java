package com.userleap.internal.sessions.util;

import android.widget.EditText;
import android.widget.ImageView;
import android.widget.VideoView;
import defpackage.gm30;
import kotlin.Metadata;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\t\"\u001a\u0010\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"\u001a\u0010\u0007\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lgm30;", "inputRedactor", "Lgm30;", "a", "()Lgm30;", "imageRedactor", "getImageRedactor", "videoRedactor", "getVideoRedactor", "userleap_release"}, k = 2, mv = {1, 8, 0})
public final class RedactorsKt {
    private static final gm30 inputRedactor = new gm30(a.c(EditText.class));
    private static final gm30 imageRedactor = new gm30(a.c(ImageView.class));
    private static final gm30 videoRedactor = new gm30(a.c(VideoView.class));

    public static final gm30 a() {
        return inputRedactor;
    }
}
