package defpackage;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yi7 implements b9f, i4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ y3e c;

    public yi7(y3e y3eVar, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                y3eVar.getClass();
                this.c = y3eVar;
                break;
            default:
                y3eVar.getClass();
                this.c = y3eVar;
                break;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                if ((obj instanceof b9f) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof b9f) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.c;
    }

    public final int hashCode() {
        switch (this.b) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // defpackage.y3e
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        y3e y3eVar = this.c;
        switch (b) {
            case 0:
                y3eVar.invoke((g9f) obj, Integer.valueOf(((Number) obj2).intValue()), Integer.valueOf(((Number) obj3).intValue()));
                break;
            default:
                y3eVar.invoke((g9f) obj, Integer.valueOf(((Number) obj2).intValue()), Integer.valueOf(((Number) obj3).intValue()));
                break;
        }
        return Unit.a;
    }
}
