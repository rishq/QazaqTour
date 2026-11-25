package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ipc extends xpc {
    public final long b;
    public final ArrayList c;
    public final kpc d;
    public final ea4 e;

    static {
        int i = ea4.e;
    }

    public ipc(long j, ArrayList arrayList, kpc kpcVar, ea4 ea4Var) {
        super(j);
        this.b = j;
        this.c = arrayList;
        this.d = kpcVar;
        this.e = ea4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ipc)) {
            return false;
        }
        ipc ipcVar = (ipc) obj;
        return this.b == ipcVar.b && this.c.equals(ipcVar.c) && this.d.equals(ipcVar.d) && Intrinsics.f(this.e, ipcVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + jwo.c(this.c, Long.hashCode(this.b) * 31, 31)) * 31;
        ea4 ea4Var = this.e;
        return iHashCode + (ea4Var == null ? 0 : ea4Var.hashCode());
    }

    public final String toString() {
        return "PhotoGalleryModel(id=" + this.b + ", photos=" + this.c + ", photoGalleryType=" + this.d + ", cardPaddingModel=" + this.e + ")";
    }
}
