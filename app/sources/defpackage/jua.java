package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jua extends vcw {
    public final y210 c;
    public final fua d;
    public final mua e;
    public final List f;
    public final boolean g;
    public final String[] h;
    public final String i;

    public jua(y210 y210Var, fua fuaVar, mua muaVar, List list, boolean z, String... strArr) {
        muaVar.getClass();
        list.getClass();
        this.c = y210Var;
        this.d = fuaVar;
        this.e = muaVar;
        this.f = list;
        this.g = z;
        this.h = strArr;
        String debugMessage = muaVar.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        this.i = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // defpackage.vmh
    public final List R() {
        return this.f;
    }

    @Override // defpackage.vmh
    public final y210 c0() {
        return this.c;
    }

    @Override // defpackage.vmh
    public final boolean d0() {
        return this.g;
    }

    @Override // defpackage.vcw, defpackage.od10
    /* JADX INFO: renamed from: k0 */
    public final vcw h0(boolean z) {
        String[] strArr = this.h;
        return new jua(this.c, this.d, this.e, this.f, z, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // defpackage.vmh
    public final kuk w() {
        return this.d;
    }
}
