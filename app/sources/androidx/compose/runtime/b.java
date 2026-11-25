package androidx.compose.runtime;

import defpackage.fqw;
import defpackage.hqw;
import defpackage.jqw;
import defpackage.kqw;
import defpackage.oqw;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final fqw a(float f) {
        return new ParcelableSnapshotMutableFloatState(f);
    }

    public static final hqw b(int i) {
        return new ParcelableSnapshotMutableIntState(i);
    }

    public static final jqw c(long j) {
        return new ParcelableSnapshotMutableLongState(j);
    }

    public static final kqw d(Object obj, oqw oqwVar) {
        return new ParcelableSnapshotMutableState(obj, oqwVar);
    }
}
