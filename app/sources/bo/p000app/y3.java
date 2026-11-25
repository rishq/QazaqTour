package bo.p000app;

import com.braze.enums.BrazeDateFormat;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import java.util.Date;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class y3 implements b2 {
    private static final String f = BrazeLogger.getBrazeLogTag((Class<?>) y3.class);
    private final z3 b;
    private final String c;
    private final int d;
    private Object e;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[z3.values().length];
            a = iArr;
            try {
                iArr[z3.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[z3.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[z3.DATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[z3.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public y3(JSONObject jSONObject) {
        this((z3) JsonUtils.optEnum(jSONObject, "property_type", z3.class, z3.UNKNOWN), jSONObject.getString("property_key"), jSONObject.getInt("comparator"));
        if (jSONObject.has("property_value")) {
            if (this.b.equals(z3.STRING)) {
                this.e = jSONObject.getString("property_value");
                return;
            }
            if (this.b.equals(z3.BOOLEAN)) {
                this.e = Boolean.valueOf(jSONObject.getBoolean("property_value"));
            } else if (this.b.equals(z3.NUMBER)) {
                this.e = Double.valueOf(jSONObject.getDouble("property_value"));
            } else if (this.b.equals(z3.DATE)) {
                this.e = Long.valueOf(jSONObject.getLong("property_value"));
            }
        }
    }

    private boolean a(Object obj, long j) {
        Date date = null;
        if (obj instanceof String) {
            try {
                date = DateTimeUtils.parseDate((String) obj, BrazeDateFormat.LONG);
            } catch (Exception e) {
                BrazeLogger.e(f, "Caught exception trying to parse date in compareTimestamps", e);
            }
        }
        if (date == null) {
            return this.d == 2;
        }
        long timeFromEpochInSeconds = DateTimeUtils.getTimeFromEpochInSeconds(date);
        long jLongValue = ((Number) this.e).longValue();
        int i = this.d;
        if (i == 15) {
            return timeFromEpochInSeconds < j + jLongValue;
        }
        if (i == 16) {
            return timeFromEpochInSeconds > j + jLongValue;
        }
        switch (i) {
            case 1:
                return timeFromEpochInSeconds == jLongValue;
            case 2:
                return timeFromEpochInSeconds != jLongValue;
            case 3:
                return timeFromEpochInSeconds > jLongValue;
            case 4:
                return timeFromEpochInSeconds >= j - jLongValue;
            case 5:
                return timeFromEpochInSeconds < jLongValue;
            case 6:
                return timeFromEpochInSeconds <= j - jLongValue;
            default:
                return false;
        }
    }

    private boolean b(Object obj) {
        if (!(obj instanceof Integer) && !(obj instanceof Double)) {
            return this.d == 2;
        }
        double dDoubleValue = ((Number) obj).doubleValue();
        double dDoubleValue2 = ((Number) this.e).doubleValue();
        int i = this.d;
        if (i == 1) {
            return dDoubleValue == dDoubleValue2;
        }
        if (i == 2) {
            return dDoubleValue != dDoubleValue2;
        }
        if (i != 3) {
            return i == 5 && dDoubleValue < dDoubleValue2;
        }
        return dDoubleValue > dDoubleValue2;
    }

    private boolean c(Object obj) {
        boolean z = obj instanceof String;
        int i = this.d;
        if (!z) {
            return i == 2 || i == 17;
        }
        if (i == 1) {
            return obj.equals(this.e);
        }
        if (i == 2) {
            return !obj.equals(this.e);
        }
        if (i == 10) {
            return a((String) this.e, (String) obj);
        }
        if (i != 17) {
            return false;
        }
        return !a((String) this.e, (String) obj);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JSONObject getJsonObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.b.equals(z3.UNKNOWN)) {
                jSONObject.put("property_type", this.b.toString());
            }
            jSONObject.put("property_key", this.c);
            jSONObject.put("comparator", this.d);
            jSONObject.put("property_value", this.e);
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.e(f, "Caught exception creating property filter Json.", e);
            return jSONObject;
        }
    }

    public y3(z3 z3Var, String str, int i) {
        this.b = z3Var;
        this.c = str;
        this.d = i;
    }

    @Override // bo.p000app.b2
    public boolean a(s2 s2Var) {
        Object objOpt;
        if (!(s2Var instanceof u2)) {
            return false;
        }
        BrazeProperties brazePropertiesC = ((u2) s2Var).c();
        if (brazePropertiesC != null) {
            try {
                objOpt = brazePropertiesC.getJsonObject().opt(this.c);
            } catch (Exception e) {
                BrazeLogger.e(f, "Caught exception checking property filter condition.", e);
                return false;
            }
        } else {
            objOpt = null;
        }
        int i = this.d;
        if (objOpt == null) {
            return i == 12 || i == 17 || i == 2;
        }
        if (i == 11) {
            return true;
        }
        if (i == 12) {
            return false;
        }
        int i2 = a.a[this.b.ordinal()];
        if (i2 == 1) {
            return c(objOpt);
        }
        if (i2 == 2) {
            return a(objOpt);
        }
        if (i2 == 3) {
            return a(objOpt, s2Var.b());
        }
        if (i2 != 4) {
            return false;
        }
        return b(objOpt);
    }

    private boolean a(Object obj) {
        boolean z = obj instanceof Boolean;
        int i = this.d;
        if (!z) {
            return i == 2;
        }
        if (i == 1) {
            return obj.equals(this.e);
        }
        if (i != 2) {
            return false;
        }
        return !obj.equals(this.e);
    }

    public static boolean a(String str, String str2) {
        return Pattern.compile(str, 2).matcher(str2).find();
    }
}
