package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sh2 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hvp c;

    public /* synthetic */ sh2(hvp hvpVar, byte b) {
        this.b = b;
        this.c = hvpVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        hvp hvpVar = this.c;
        switch (b) {
            case 0:
                mh2 mh2Var = (mh2) obj;
                if (!Intrinsics.f(mh2Var, ih2.a)) {
                    if (mh2Var instanceof hh2) {
                        hvpVar.c("Error authenticating", ((hh2) mh2Var).a);
                    } else if (mh2Var instanceof jh2) {
                        hvpVar.e("Network response complete");
                    } else if (mh2Var instanceof kh2) {
                        hvpVar.e("Me update completed");
                    } else {
                        if (!Intrinsics.f(mh2Var, lh2.a)) {
                            k530.a();
                            return null;
                        }
                        hvpVar.b("");
                    }
                }
                return Unit.a;
            case 1:
                zh2 zh2Var = (zh2) obj;
                if (!Intrinsics.f(zh2Var, vh2.a)) {
                    if (zh2Var instanceof uh2) {
                        hvpVar.c("Error authenticating", ((uh2) zh2Var).a);
                    } else if (zh2Var instanceof wh2) {
                        hvpVar.e("Network response complete");
                    } else if (zh2Var instanceof xh2) {
                        hvpVar.e("Me update completed");
                    } else {
                        if (!Intrinsics.f(zh2Var, yh2.a)) {
                            k530.a();
                            return null;
                        }
                        hvpVar.b("");
                    }
                }
                return Unit.a;
            case 2:
                li2 li2Var = (li2) obj;
                if (!Intrinsics.f(li2Var, hi2.a)) {
                    if (li2Var instanceof gi2) {
                        hvpVar.c("Error authenticating", ((gi2) li2Var).a);
                    } else if (li2Var instanceof ii2) {
                        hvpVar.e("Network response complete");
                    } else if (li2Var instanceof ji2) {
                        hvpVar.e("Me update completed");
                    } else {
                        if (!Intrinsics.f(li2Var, ki2.a)) {
                            k530.a();
                            return null;
                        }
                        hvpVar.b("");
                    }
                }
                return Unit.a;
            default:
                dj2 dj2Var = (dj2) obj;
                if (!Intrinsics.f(dj2Var, zi2.a)) {
                    if (dj2Var instanceof yi2) {
                        hvpVar.c("Error registering", ((yi2) dj2Var).a);
                    } else if (dj2Var instanceof aj2) {
                        hvpVar.e("Network response complete");
                    } else if (dj2Var instanceof bj2) {
                        hvpVar.e("Me update completed");
                    } else {
                        if (!Intrinsics.f(dj2Var, cj2.a)) {
                            k530.a();
                            return null;
                        }
                        hvpVar.b("");
                    }
                }
                return Unit.a;
        }
    }
}
