package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cmg extends qjq {
    public final boolean m;

    public cmg(String str, zhe zheVar) {
        super(str, zheVar, 1);
        this.m = true;
    }

    @Override // defpackage.qjq
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cmg) {
            emv emvVar = (emv) obj;
            if (Intrinsics.f(this.a, emvVar.i())) {
                cmg cmgVar = (cmg) obj;
                if (cmgVar.m && Arrays.equals((emv[]) this.k.getValue(), (emv[]) cmgVar.k.getValue())) {
                    int iE = emvVar.e();
                    int i = this.c;
                    if (i == iE) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (Intrinsics.f(h(i2).i(), emvVar.h(i2).i()) && Intrinsics.f(h(i2).b(), emvVar.h(i2).b())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.qjq
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // defpackage.emv
    public final boolean isInline() {
        return this.m;
    }
}
