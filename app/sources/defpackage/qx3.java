package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qx3 {
    public static final a Companion = new a(null);
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    private Double age;
    private String birthday;
    private String height;
    private String sex;
    private String weight;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    public enum b {
        UNSPECIFIED(""),
        MALE("m"),
        FEMALE("f");

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
        private final String indicator;

        b(String str) {
            this.indicator = str;
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        public final String getIndicator() {
            return this.indicator;
        }
    }

    public qx3(String str, String str2, Double d, String str3, String str4) {
        this.sex = str;
        this.birthday = str2;
        this.age = d;
        this.height = str3;
        this.weight = str4;
    }

    public static /* synthetic */ qx3 copy$default(qx3 qx3Var, String str, String str2, Double d, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qx3Var.sex;
        }
        if ((i & 2) != 0) {
            str2 = qx3Var.birthday;
        }
        if ((i & 4) != 0) {
            d = qx3Var.age;
        }
        if ((i & 8) != 0) {
            str3 = qx3Var.height;
        }
        if ((i & 16) != 0) {
            str4 = qx3Var.weight;
        }
        String str5 = str4;
        Double d2 = d;
        return qx3Var.copy(str, str2, d2, str3, str5);
    }

    public final String component1() {
        return this.sex;
    }

    public final String component2() {
        return this.birthday;
    }

    public final Double component3() {
        return this.age;
    }

    public final String component4() {
        return this.height;
    }

    public final String component5() {
        return this.weight;
    }

    public final qx3 copy(String str, String str2, Double d, String str3, String str4) {
        return new qx3(str, str2, d, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qx3)) {
            return false;
        }
        qx3 qx3Var = (qx3) obj;
        return Intrinsics.f(this.sex, qx3Var.sex) && Intrinsics.f(this.birthday, qx3Var.birthday) && Intrinsics.f(this.age, qx3Var.age) && Intrinsics.f(this.height, qx3Var.height) && Intrinsics.f(this.weight, qx3Var.weight);
    }

    public final Double getAge() {
        return this.age;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final Date getBirthdayDate() {
        String str = this.birthday;
        if (str == null || str.length() == 0) {
            return null;
        }
        return dateFormat.parse(this.birthday);
    }

    public final Double getCalculatedAge() {
        Date birthdayDate = getBirthdayDate();
        if (birthdayDate == null) {
            return null;
        }
        return Double.valueOf((new Date().getTime() - birthdayDate.getTime()) / 3.1536E10d);
    }

    public final String getHeight() {
        return this.height;
    }

    public final Double getHeightDoubleCM() {
        String str = this.height;
        if (str != null) {
            return kotlin.text.b.f(str);
        }
        return null;
    }

    public final String getSex() {
        return this.sex;
    }

    public final b getSexEnum() {
        if (this.sex == null) {
            return null;
        }
        b[] bVarArrValues = b.values();
        ArrayList arrayList = new ArrayList();
        for (b bVar : bVarArrValues) {
            if (c.n(bVar.getIndicator(), this.sex, true)) {
                arrayList.add(bVar);
            }
        }
        return (b) CollectionsKt.firstOrNull(arrayList);
    }

    public final String getWeight() {
        return this.weight;
    }

    public final Double getWeightDoubleKG() {
        String str = this.weight;
        if (str != null) {
            return kotlin.text.b.f(str);
        }
        return null;
    }

    public int hashCode() {
        String str = this.sex;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.birthday;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.age;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.height;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.weight;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setAge(Double d) {
        this.age = d;
    }

    public final void setBirthday(String str) {
        this.birthday = str;
    }

    public final void setBirthdayDate(Date date) {
        if (date != null) {
            this.birthday = dateFormat.format(date);
        } else {
            this.birthday = null;
        }
    }

    public final void setHeight(String str) {
        this.height = str;
    }

    public final void setHeightDoubleCM(Double d) {
        this.height = d != null ? String.valueOf(d.doubleValue()) : null;
    }

    public final void setSex(String str) {
        this.sex = str;
    }

    public final void setSexEnum(b bVar) {
        this.sex = bVar != null ? bVar.getIndicator() : null;
    }

    public final void setWeight(String str) {
        this.weight = str;
    }

    public final void setWeightDoubleKG(Double d) {
        this.weight = d != null ? String.valueOf(d.doubleValue()) : null;
    }

    public String toString() {
        String str = this.sex;
        String str2 = this.birthday;
        Double d = this.age;
        String str3 = this.height;
        String str4 = this.weight;
        StringBuilder sbW = rr4.w("CalorieInfo(sex=", str, ", birthday=", str2, ", age=");
        sbW.append(d);
        sbW.append(", height=");
        sbW.append(str3);
        sbW.append(", weight=");
        return u.p(sbW, str4, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }
}
