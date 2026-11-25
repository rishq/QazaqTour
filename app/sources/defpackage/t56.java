package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t56 {
    public static final Object toDomain(s56.a aVar) {
        s56.a.b.C0096a primaryReason;
        aVar.getClass();
        try {
            ect ectVar = gct.c;
            String name = aVar.getName();
            if (name == null) {
                throw new IllegalStateException("name is a required field");
            }
            String id = aVar.getId();
            if (id == null) {
                throw new IllegalStateException("id is a required field");
            }
            long j = Long.parseLong(id);
            String cityName = aVar.getCityName();
            if (cityName == null) {
                throw new IllegalStateException("cityName is a required field");
            }
            String stateName = aVar.getStateName();
            if (stateName == null) {
                throw new IllegalStateException("stateName is a required field");
            }
            String countryName = aVar.getCountryName();
            if (countryName == null) {
                throw new IllegalStateException("countryName is a required field");
            }
            jdr jdrVar = new jdr(cityName, stateName, countryName);
            Boolean boolIsPro = aVar.isPro();
            boolean zBooleanValue = boolIsPro != null ? boolIsPro.booleanValue() : false;
            s56.a.b justification = aVar.getJustification();
            return new ruk(name, j, jdrVar, zBooleanValue, (justification == null || (primaryReason = justification.getPrimaryReason()) == null) ? null : toDomain(primaryReason));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final quk toDomain(s56.a.b.C0096a c0096a) {
        c0096a.getClass();
        Double score = c0096a.getScore();
        double dDoubleValue = score != null ? score.doubleValue() : -1.0d;
        String label = c0096a.getLabel();
        if (label == null) {
            label = "";
        }
        String type = c0096a.getType();
        return new quk(type != null ? type : "", dDoubleValue, label);
    }
}
