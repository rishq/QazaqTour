package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vmd {
    public static final vmd b = new vmd();
    public static final vmd c = new vmd();
    public static final vmd d = new vmd();
    public final cil a = new cil(new xmd[16]);

    public static void a(vmd vmdVar) {
        vmdVar.getClass();
        if (vmdVar == b) {
            k530.f("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        if (vmdVar == c) {
            k530.f("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        cil cilVar = vmdVar.a;
        int i = cilVar.d;
        if (i == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return;
        }
        Object[] objArr = cilVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = (xmd) objArr[i2];
            if (!((n7l) obj).b.o) {
                gmg.b("visitChildren called on an unattached node");
            }
            cil cilVar2 = new cil(new n7l[16]);
            n7l n7lVar = ((n7l) obj).b;
            n7l n7lVar2 = n7lVar.g;
            if (n7lVar2 == null) {
                ln1.g(cilVar2, n7lVar);
            } else {
                cilVar2.c(n7lVar2);
            }
            while (true) {
                int i3 = cilVar2.d;
                if (i3 == 0) {
                    break;
                }
                n7l n7lVarT0 = (n7l) cilVar2.n(i3 - 1);
                if ((n7lVarT0.e & 1024) == 0) {
                    ln1.g(cilVar2, n7lVarT0);
                } else {
                    while (n7lVarT0 != null) {
                        if ((n7lVarT0.d & 1024) != 0) {
                            cil cilVar3 = null;
                            while (n7lVarT0 != null) {
                                if (n7lVarT0 instanceof gnd) {
                                    if (((gnd) n7lVarT0).j1(7)) {
                                        break;
                                    }
                                } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                    int i4 = 0;
                                    for (n7l n7lVar3 = ((du8) n7lVarT0).q; n7lVar3 != null; n7lVar3 = n7lVar3.g) {
                                        if ((n7lVar3.d & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                n7lVarT0 = n7lVar3;
                                            } else {
                                                if (cilVar3 == null) {
                                                    cilVar3 = new cil(new n7l[16]);
                                                }
                                                if (n7lVarT0 != null) {
                                                    cilVar3.c(n7lVarT0);
                                                    n7lVarT0 = null;
                                                }
                                                cilVar3.c(n7lVar3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                n7lVarT0 = ln1.t0(cilVar3);
                            }
                            break;
                        }
                        n7lVarT0 = n7lVarT0.g;
                    }
                }
            }
        }
    }
}
