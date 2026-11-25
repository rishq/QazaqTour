package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jw {
    public static final jw ExchangeToken;
    public static final jw InvalidateIdentityRefreshToken;
    public static final jw InvalidateIdentityToken;
    public static final jw InvalidateLegacyToken;
    public static final jw None;
    public static final jw ResetTokenExchange;
    public static final /* synthetic */ jw[] b;
    public static final /* synthetic */ yra c;

    static {
        jw jwVar = new jw("None", 0);
        None = jwVar;
        jw jwVar2 = new jw("ExchangeToken", 1);
        ExchangeToken = jwVar2;
        jw jwVar3 = new jw("ResetTokenExchange", 2);
        ResetTokenExchange = jwVar3;
        jw jwVar4 = new jw("InvalidateIdentityToken", 3);
        InvalidateIdentityToken = jwVar4;
        jw jwVar5 = new jw("InvalidateIdentityRefreshToken", 4);
        InvalidateIdentityRefreshToken = jwVar5;
        jw jwVar6 = new jw("InvalidateLegacyToken", 5);
        InvalidateLegacyToken = jwVar6;
        jw[] jwVarArr = {jwVar, jwVar2, jwVar3, jwVar4, jwVar5, jwVar6};
        b = jwVarArr;
        c = new yra(jwVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jw valueOf(String str) {
        return (jw) Enum.valueOf(jw.class, str);
    }

    public static jw[] values() {
        return (jw[]) b.clone();
    }
}
