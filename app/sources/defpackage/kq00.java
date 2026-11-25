package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u0013\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u001a\u0010\u001a\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u001d\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001e"}, d2 = {"Lkq00;", "", "", "a", "J", "getTranslationId", "()J", "translationId", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "translatedText", "c", "getFieldName", "fieldName", "", DateTokenConverter.CONVERTER_KEY, "Z", "isSource", "()Z", "e", "getSourceRemoteId", "sourceRemoteId", "f", "getSourceModelName", "sourceModelName", "g", "getTranslationMethod", "translationMethod", "infra-translations"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class kq00 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final long translationId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("content")
    private final String translatedText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("column_name")
    private final String fieldName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("is_source")
    private final boolean isSource;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("row_id")
    private final long sourceRemoteId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("table")
    private final String sourceModelName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("translated_by")
    private final String translationMethod;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTranslatedText() {
        return this.translatedText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq00)) {
            return false;
        }
        kq00 kq00Var = (kq00) obj;
        return this.translationId == kq00Var.translationId && Intrinsics.f(this.translatedText, kq00Var.translatedText) && Intrinsics.f(this.fieldName, kq00Var.fieldName) && this.isSource == kq00Var.isSource && this.sourceRemoteId == kq00Var.sourceRemoteId && Intrinsics.f(this.sourceModelName, kq00Var.sourceModelName) && Intrinsics.f(this.translationMethod, kq00Var.translationMethod);
    }

    public final int hashCode() {
        Long.hashCode(this.translationId);
        this.translatedText.getClass();
        this.fieldName.getClass();
        Boolean.hashCode(this.isSource);
        throw null;
    }

    public final String toString() {
        long j = this.translationId;
        String str = this.translatedText;
        String str2 = this.fieldName;
        boolean z = this.isSource;
        long j2 = this.sourceRemoteId;
        String str3 = this.sourceModelName;
        String str4 = this.translationMethod;
        StringBuilder sbS = rr4.s(j, "TranslationResponse(translationId=", ", translatedText=", str);
        sbS.append(", fieldName=");
        sbS.append(str2);
        sbS.append(", isSource=");
        sbS.append(z);
        u.B(j2, ", language=null, sourceRemoteId=", ", sourceModelName=", sbS);
        return rr4.r(sbS, str3, ", translationMethod=", str4, ")");
    }
}
