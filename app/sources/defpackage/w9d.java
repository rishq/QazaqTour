package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w9d implements m8d {
    public final /* synthetic */ byte b;
    public final e6x c;

    public w9d(byte b) {
        this.b = b;
        switch (b) {
            case 2:
                this.c = al6.O(new akw());
                break;
            case 3:
                this.c = al6.O(qck.TwoD);
                break;
            default:
                this.c = al6.O(new guj(15));
                break;
        }
    }

    @Override // defpackage.m8d
    public final void J4(l7d l7dVar) {
        Object value;
        gtj gtjVar;
        Object value2;
        gtj gtjVar2;
        Object value3;
        gtj gtjVar3;
        Object value4;
        gtj gtjVar4;
        Object value5;
        gtj gtjVar5;
        d8d d8dVar;
        Object value6;
        guj gujVar;
        Object value7;
        guj gujVar2;
        Object value8;
        guj gujVar3;
        Object value9;
        guj gujVar4;
        double d;
        boolean z;
        Object value10;
        guj gujVar5;
        Object value11;
        byte b = this.b;
        e6x e6xVar = this.c;
        l7dVar.getClass();
        switch (b) {
            case 0:
                if (l7dVar instanceof x9d) {
                    x9d x9dVar = (x9d) l7dVar;
                    if (x9dVar instanceof d8d) {
                        do {
                            value5 = e6xVar.getValue();
                            gtjVar5 = (gtj) value5;
                            gtjVar5.getClass();
                            d8dVar = (d8d) l7dVar;
                        } while (!e6xVar.k(value5, gtj.a(gtjVar5, d8dVar.a, d8dVar.b, 0, false, false, 499)));
                    } else if (x9dVar instanceof r7d) {
                        do {
                            value4 = e6xVar.getValue();
                            gtjVar4 = (gtj) value4;
                            gtjVar4.getClass();
                        } while (!e6xVar.k(value4, gtj.a(gtjVar4, null, null, 0, false, false, 495)));
                    } else if (x9dVar instanceof e8d) {
                        do {
                            value3 = e6xVar.getValue();
                            gtjVar3 = (gtj) value3;
                            gtjVar3.getClass();
                        } while (!e6xVar.k(value3, gtj.a(gtjVar3, null, null, ((e8d) l7dVar).a, false, false, 447)));
                    } else if (x9dVar instanceof l8d) {
                        do {
                            value2 = e6xVar.getValue();
                            gtjVar2 = (gtj) value2;
                            gtjVar2.getClass();
                        } while (!e6xVar.k(value2, gtj.a(gtjVar2, null, null, 0, ((l8d) l7dVar).a, false, 383)));
                    } else if (!(x9dVar instanceof h8d)) {
                        k530.a();
                    } else {
                        do {
                            value = e6xVar.getValue();
                            gtjVar = (gtj) value;
                            gtjVar.getClass();
                        } while (!e6xVar.k(value, gtj.a(gtjVar, null, null, 0, false, ((h8d) l7dVar).a, 255)));
                    }
                }
                break;
            case 1:
                if (l7dVar instanceof y9d) {
                    y9d y9dVar = (y9d) l7dVar;
                    if (y9dVar instanceof c7d) {
                        do {
                            value10 = e6xVar.getValue();
                            gujVar5 = (guj) value10;
                            gujVar5.getClass();
                        } while (!e6xVar.k(value10, guj.a(gujVar5, true, false, 0.0d, false, 14)));
                    } else if (y9dVar instanceof e7d) {
                        do {
                            value9 = e6xVar.getValue();
                            gujVar4 = (guj) value9;
                            gujVar4.getClass();
                            qt8 qt8Var = ((e7d) l7dVar).a.d;
                            d = 360.0d - (qt8Var != null ? qt8Var.a : 0.0d);
                            z = false;
                            if (qt8Var != null) {
                                double d2 = qt8Var.a;
                                boolean z2 = d2 < -0.01d;
                                boolean z3 = d2 > 0.01d;
                                if (z2 || z3) {
                                    z = true;
                                }
                            }
                        } while (!e6xVar.k(value9, guj.a(gujVar4, false, false, d, z, 3)));
                    } else if (y9dVar instanceof y7d) {
                        do {
                            value8 = e6xVar.getValue();
                            gujVar3 = (guj) value8;
                            gujVar3.getClass();
                            int i = uad.t;
                        } while (!e6xVar.k(value8, guj.a(gujVar3, false, false, 0.0d, false, 3)));
                    } else if (y9dVar instanceof a8d) {
                        do {
                            value7 = e6xVar.getValue();
                            gujVar2 = (guj) value7;
                            gujVar2.getClass();
                        } while (!e6xVar.k(value7, guj.a(gujVar2, false, ((a8d) l7dVar).a, 0.0d, false, 13)));
                    } else if (!(y9dVar instanceof w7d)) {
                        k530.a();
                    } else {
                        do {
                            value6 = e6xVar.getValue();
                            gujVar = (guj) value6;
                            gujVar.getClass();
                        } while (!e6xVar.k(value6, guj.a(gujVar, ((w7d) l7dVar).a, false, 0.0d, false, 14)));
                    }
                }
                break;
            case 2:
                break;
            default:
                if (l7dVar instanceof a8d) {
                    qck qckVar = ((a8d) l7dVar).a ? qck.ThreeD : qck.TwoD;
                    do {
                        value11 = e6xVar.getValue();
                    } while (!e6xVar.k(value11, qckVar));
                }
                break;
        }
    }

    public w9d(n030 n030Var, ymg ymgVar) {
        this.b = (byte) 0;
        this.c = al6.O(new gtj(n030Var.k() == vok.Metric, true, 476, ymgVar.n()));
    }
}
