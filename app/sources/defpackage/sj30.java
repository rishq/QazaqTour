package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sj30 implements FilenameFilter {
    public final /* synthetic */ long a;
    public final /* synthetic */ long b;

    public /* synthetic */ sj30(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        str.getClass();
        if (!TextUtils.isDigitsOnly(str)) {
            return false;
        }
        long j = Long.parseLong(str);
        return this.a <= j && j <= this.b;
    }
}
