package defpackage;

import androidx.media3.common.DrmInitData;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rvf extends svf {
    public final String m;
    public final sfg n;

    public rvf(String str, rvf rvfVar, String str2, long j, int i, long j2, DrmInitData drmInitData, String str3, String str4, long j3, long j4, boolean z, List list) {
        super(str, rvfVar, j, i, j2, drmInitData, str3, str4, j3, j4, z);
        this.m = str2;
        this.n = sfg.u(list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rvf(long j, long j2, String str, String str2, String str3) {
        this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j, j2, false, cqs.f);
        ofg ofgVar = sfg.c;
    }
}
