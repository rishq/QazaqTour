package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lq30 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ r740 e;

    public /* synthetic */ lq30(r740 r740Var, String str, long j, byte b) {
        this.b = b;
        this.c = str;
        this.d = j;
        this.e = r740Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        long j = this.d;
        String str = this.c;
        r740 r740Var = this.e;
        switch (b) {
            case 0:
                r740Var.S1();
                cn1.u(str);
                j52 j52Var = r740Var.e;
                if (j52Var.isEmpty()) {
                    r740Var.f = j;
                }
                Integer num = (Integer) j52Var.get(str);
                if (num != null) {
                    j52Var.put(str, Integer.valueOf(num.intValue() + 1));
                } else if (j52Var.d < 100) {
                    j52Var.put(str, 1);
                    r740Var.d.put(str, Long.valueOf(j));
                } else {
                    r740Var.j().k.b("Too many ads visible");
                }
                break;
            default:
                r740Var.S1();
                j52 j52Var2 = r740Var.d;
                cn1.u(str);
                j52 j52Var3 = r740Var.e;
                Integer num2 = (Integer) j52Var3.get(str);
                if (num2 == null) {
                    r740Var.j().h.a(str, "Call to endAdUnitExposure for unknown ad unit id");
                } else {
                    du60 du60VarC2 = r740Var.W1().c2(false);
                    int iIntValue = num2.intValue() - 1;
                    if (iIntValue != 0) {
                        j52Var3.put(str, Integer.valueOf(iIntValue));
                    } else {
                        j52Var3.remove(str);
                        Long l = (Long) j52Var2.get(str);
                        if (l == null) {
                            r740Var.j().h.b("First ad unit exposure time was never set");
                        } else {
                            long jLongValue = j - l.longValue();
                            j52Var2.remove(str);
                            r740Var.b2(str, jLongValue, du60VarC2);
                        }
                        if (j52Var3.isEmpty()) {
                            long j2 = r740Var.f;
                            if (j2 != 0) {
                                r740Var.a2(j - j2, du60VarC2);
                                r740Var.f = 0L;
                            } else {
                                r740Var.j().h.b("First ad exposure time was never set");
                            }
                        }
                    }
                }
                break;
        }
    }
}
