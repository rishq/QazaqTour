package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class hwa extends jwa {
    public final int a;
    public final int b;
    public final /* synthetic */ byte c;

    public hwa(int i, int i2, byte b) {
        this.c = b;
        this.a = i;
        this.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jwa
    public final boolean a(d0a d0aVar, d0a d0aVar2) {
        int iE;
        d0a d0aVar3 = (d0a) d0aVar2.b;
        if (d0aVar3 != null && !(d0aVar3 instanceof sk9)) {
            switch (this.c) {
                case 0:
                    iE = d0aVar2.E() + 1;
                    break;
                case 1:
                    d0a d0aVar4 = (d0a) d0aVar2.b;
                    if (d0aVar4 == null) {
                        iE = 0;
                    } else {
                        d0aVar4.getClass();
                        iE = new g0a(d0aVar4.A()).size() - d0aVar2.E();
                    }
                    break;
                case 2:
                    d0a d0aVar5 = (d0a) d0aVar2.b;
                    if (d0aVar5 == null) {
                        iE = 0;
                    } else {
                        d0aVar5.getClass();
                        g0a g0aVar = new g0a(d0aVar5.A());
                        int i = 0;
                        for (int iE2 = d0aVar2.E(); iE2 < g0aVar.size(); iE2++) {
                            if (((d0a) g0aVar.get(iE2)).e.equals(d0aVar2.e)) {
                                i++;
                            }
                        }
                        iE = i;
                    }
                    break;
                default:
                    d0a d0aVar6 = (d0a) d0aVar2.b;
                    if (d0aVar6 == null) {
                        iE = 0;
                    } else {
                        d0aVar6.getClass();
                        iE = 0;
                        for (d0a d0aVar7 : new g0a(d0aVar6.A())) {
                            if (d0aVar7.e.equals(d0aVar2.e)) {
                                iE++;
                            }
                            if (d0aVar7 == d0aVar2) {
                                break;
                            }
                        }
                    }
                    break;
            }
            int i2 = this.a;
            int i3 = this.b;
            if (i2 != 0) {
                int i4 = iE - i3;
                if (i4 * i2 >= 0 && i4 % i2 == 0) {
                    return true;
                }
            } else if (iE == i3) {
                return true;
            }
        }
        return false;
    }

    public final String b() {
        switch (this.c) {
            case 0:
                return "nth-child";
            case 1:
                return "nth-last-child";
            case 2:
                return "nth-last-of-type";
            default:
                return "nth-of-type";
        }
    }

    public String toString() {
        int i = this.b;
        int i2 = this.a;
        if (i2 == 0) {
            return String.format(":%s(%d)", b(), Integer.valueOf(i));
        }
        return i == 0 ? String.format(":%s(%dn)", b(), Integer.valueOf(i2)) : String.format(":%s(%dn%+d)", b(), Integer.valueOf(i2), Integer.valueOf(i));
    }
}
