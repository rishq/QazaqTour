package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xdx extends zdx {
    public final ko40 b;

    public xdx(jwa jwaVar) {
        this.a = jwaVar;
        this.b = new ko40(jwaVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:70:0x00a1 A[EDGE_INSN: B:70:0x00a1->B:53:0x00a1 BREAK  A[LOOP:1: B:8:0x0023->B:71:0x0023], SYNTHETIC] */
    @Override // defpackage.jwa
    public final boolean a(d0a d0aVar, d0a d0aVar2) {
        x4n x4nVar;
        for (int i = 0; i < d0aVar2.g.size(); i++) {
            m4n m4nVar = (m4n) d0aVar2.j().get(i);
            if (m4nVar instanceof d0a) {
                d0a d0aVar3 = (d0a) m4nVar;
                ko40 ko40Var = this.b;
                ko40Var.c = d0aVar2;
                ko40Var.d = null;
                int i2 = 0;
                m4n m4nVar2 = d0aVar3;
                while (m4nVar2 != null) {
                    if (m4nVar2 instanceof d0a) {
                        d0a d0aVar4 = (d0a) m4nVar2;
                        if (((jwa) ko40Var.e).a((d0a) ko40Var.c, d0aVar4)) {
                            ko40Var.d = d0aVar4;
                            x4nVar = x4n.STOP;
                        } else {
                            x4nVar = x4n.CONTINUE;
                        }
                    } else {
                        x4nVar = x4n.CONTINUE;
                    }
                    if (x4nVar == x4n.STOP) {
                        break;
                    }
                    if (x4nVar != x4n.CONTINUE || m4nVar2.f() <= 0) {
                        while (m4nVar2.n() == null && i2 > 0) {
                            x4n x4nVar2 = x4n.CONTINUE;
                            if (x4nVar == x4nVar2 || x4nVar == x4n.SKIP_CHILDREN) {
                                if (x4nVar2 == x4n.STOP) {
                                    break;
                                }
                                x4nVar = x4nVar2;
                            }
                            m4n m4nVar3 = m4nVar2.b;
                            i2--;
                            if (x4nVar == x4n.REMOVE) {
                                m4nVar2.u();
                            }
                            x4nVar = x4nVar2;
                            m4nVar2 = m4nVar3;
                        }
                        x4n x4nVar3 = x4n.CONTINUE;
                        if (x4nVar == x4nVar3 || x4nVar == x4n.SKIP_CHILDREN) {
                            if (x4nVar3 == x4n.STOP) {
                                break;
                            }
                            x4nVar = x4nVar3;
                            if (m4nVar2 == d0aVar3) {
                                break;
                            }
                            m4n m4nVarN = m4nVar2.n();
                            if (x4nVar == x4n.REMOVE) {
                                m4nVar2.u();
                            }
                            m4nVar2 = m4nVarN;
                        } else {
                            if (m4nVar2 == d0aVar3) {
                                break;
                                break;
                            }
                            m4n m4nVarN2 = m4nVar2.n();
                            if (x4nVar == x4n.REMOVE) {
                                m4nVar2.u();
                            }
                            m4nVar2 = m4nVarN2;
                        }
                    } else {
                        m4nVar2 = (m4n) m4nVar2.j().get(0);
                        i2++;
                    }
                }
                if (((d0a) ko40Var.d) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        return String.format(":has(%s)", this.a);
    }
}
