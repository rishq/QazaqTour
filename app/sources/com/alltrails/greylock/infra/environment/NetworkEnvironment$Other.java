package com.alltrails.greylock.infra.environment;

import defpackage.d6e;
import defpackage.fbu;
import defpackage.rr4;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\u000b¨\u0006\""}, d2 = {"com/alltrails/greylock/infra/environment/NetworkEnvironment$Other", "Lcom/alltrails/greylock/infra/environment/a;", "", "apiHost", "apiUrl", "websiteHost", "shortName", "websiteUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "Lcom/alltrails/greylock/infra/environment/NetworkEnvironment$Other;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/alltrails/greylock/infra/environment/NetworkEnvironment$Other;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getApiHost", "getApiUrl", "getWebsiteHost", "getShortName", "getWebsiteUrl", "greylock-infra-environment"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class NetworkEnvironment$Other extends a {
    private final String apiHost;
    private final String apiUrl;
    private final String shortName;
    private final String websiteHost;
    private final String websiteUrl;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NetworkEnvironment$Other(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String strB = (i & 2) != 0 ? d6e.B("https://", str, "xxxxxxxxxxxxxxx") : str2;
        String str6 = (i & 4) != 0 ? str : str3;
        this(str, strB, str6, (i & 8) != 0 ? str : str4, (i & 16) != 0 ? d6e.B("https://", str6, "/") : str5);
    }

    public static /* synthetic */ NetworkEnvironment$Other copy$default(NetworkEnvironment$Other networkEnvironment$Other, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = networkEnvironment$Other.apiHost;
        }
        if ((i & 2) != 0) {
            str2 = networkEnvironment$Other.apiUrl;
        }
        if ((i & 4) != 0) {
            str3 = networkEnvironment$Other.websiteHost;
        }
        if ((i & 8) != 0) {
            str4 = networkEnvironment$Other.shortName;
        }
        if ((i & 16) != 0) {
            str5 = networkEnvironment$Other.websiteUrl;
        }
        String str6 = str5;
        String str7 = str3;
        return networkEnvironment$Other.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiHost() {
        return this.apiHost;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getApiUrl() {
        return this.apiUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWebsiteHost() {
        return this.websiteHost;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShortName() {
        return this.shortName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWebsiteUrl() {
        return this.websiteUrl;
    }

    public final NetworkEnvironment$Other copy(String apiHost, String apiUrl, String websiteHost, String shortName, String websiteUrl) {
        apiHost.getClass();
        apiUrl.getClass();
        websiteHost.getClass();
        shortName.getClass();
        websiteUrl.getClass();
        return new NetworkEnvironment$Other(apiHost, apiUrl, websiteHost, shortName, websiteUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkEnvironment$Other)) {
            return false;
        }
        NetworkEnvironment$Other networkEnvironment$Other = (NetworkEnvironment$Other) other;
        return Intrinsics.f(this.apiHost, networkEnvironment$Other.apiHost) && Intrinsics.f(this.apiUrl, networkEnvironment$Other.apiUrl) && Intrinsics.f(this.websiteHost, networkEnvironment$Other.websiteHost) && Intrinsics.f(this.shortName, networkEnvironment$Other.shortName) && Intrinsics.f(this.websiteUrl, networkEnvironment$Other.websiteUrl);
    }

    @Override // com.alltrails.greylock.infra.environment.a
    public String getApiHost() {
        return this.apiHost;
    }

    @Override // com.alltrails.greylock.infra.environment.a
    public String getApiUrl() {
        return this.apiUrl;
    }

    @Override // com.alltrails.greylock.infra.environment.a
    public String getShortName() {
        return this.shortName;
    }

    @Override // com.alltrails.greylock.infra.environment.a
    public String getWebsiteHost() {
        return this.websiteHost;
    }

    @Override // com.alltrails.greylock.infra.environment.a
    public String getWebsiteUrl() {
        return this.websiteUrl;
    }

    public int hashCode() {
        return this.websiteUrl.hashCode() + fbu.a(fbu.a(fbu.a(this.apiHost.hashCode() * 31, 31, this.apiUrl), 31, this.websiteHost), 31, this.shortName);
    }

    public String toString() {
        String str = this.apiHost;
        String str2 = this.apiUrl;
        String str3 = this.websiteHost;
        String str4 = this.shortName;
        String str5 = this.websiteUrl;
        StringBuilder sbW = rr4.w("Other(apiHost=", str, ", apiUrl=", str2, ", websiteHost=");
        rr4.B(sbW, str3, ", shortName=", str4, ", websiteUrl=");
        return u.p(sbW, str5, ")");
    }

    public NetworkEnvironment$Other(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.apiHost = str;
        this.apiUrl = str2;
        this.websiteHost = str3;
        this.shortName = str4;
        this.websiteUrl = str5;
    }
}
