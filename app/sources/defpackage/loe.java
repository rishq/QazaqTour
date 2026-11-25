package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class loe {
    public final ofy a;

    public loe(ofy ofyVar, byte b) {
        ofyVar.getClass();
        switch (b) {
            case 1:
                this.a = ofyVar;
                break;
            default:
                this.a = ofyVar;
                break;
        }
    }

    public static nhy a(double d, double d2) {
        int iFloor;
        double dSin = Math.sin(Math.toRadians(d2));
        double dLog = 0.5d - ((Math.log((dSin + 1.0d) / (1.0d - dSin)) * 0.25d) / 3.141592653589793d);
        Double dValueOf = Double.valueOf((d / 360.0d) + 0.5d);
        Double dValueOf2 = Double.valueOf(dLog);
        double dDoubleValue = dValueOf.doubleValue();
        double dDoubleValue2 = dValueOf2.doubleValue();
        double dPow = Math.pow(2.0d, 12.0d);
        int iFloor2 = 0;
        if (dDoubleValue <= 0.0d) {
            iFloor = 0;
        } else {
            iFloor = (int) (dDoubleValue >= 1.0d ? dPow - 1.0d : Math.floor((dDoubleValue + 1.0E-14d) * dPow));
        }
        if (dDoubleValue2 > 0.0d) {
            iFloor2 = dDoubleValue2 >= 1.0d ? (int) (dPow - 1.0d) : (int) Math.floor((dDoubleValue2 + 1.0E-14d) * dPow);
        }
        return new nhy(iFloor, iFloor2);
    }
}
