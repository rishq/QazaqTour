package com.alltrails.greylock.infra.environment;

import defpackage.d6e;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0014\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0006R\u001a\u0010\u0016\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0006R\u001a\u0010\u0018\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0006¨\u0006\u001a"}, d2 = {"com/alltrails/greylock/infra/environment/NetworkEnvironment$AlphaMostpaths", "Lcom/alltrails/greylock/infra/environment/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "apiHost", "Ljava/lang/String;", "getApiHost", "apiUrl", "getApiUrl", "shortName", "getShortName", "websiteHost", "getWebsiteHost", "websiteUrl", "getWebsiteUrl", "greylock-infra-environment"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class NetworkEnvironment$AlphaMostpaths extends a {
    public static final NetworkEnvironment$AlphaMostpaths INSTANCE;
    private static final String apiHost;
    private static final String apiUrl;
    private static final String shortName;
    private static final String websiteHost;
    private static final String websiteUrl;

    static {
        NetworkEnvironment$AlphaMostpaths networkEnvironment$AlphaMostpaths = new NetworkEnvironment$AlphaMostpaths();
        INSTANCE = networkEnvironment$AlphaMostpaths;
        apiHost = "invalid.local.inval";
        apiUrl = d6e.B("https://", networkEnvironment$AlphaMostpaths.getApiHost(), "xxxxxxxxxxxxxxx");
        shortName = "alpha";
        websiteHost = "invalid.local.inval";
        websiteUrl = d6e.B("https://", networkEnvironment$AlphaMostpaths.getWebsiteHost(), "/");
    }

    private NetworkEnvironment$AlphaMostpaths() {
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof NetworkEnvironment$AlphaMostpaths);
    }

    @Override // com.alltrails.greylock.infra.environment.a
    public String getApiHost() {
        return apiHost;
    }

    @Override // com.alltrails.greylock.infra.environment.a
    public String getApiUrl() {
        return apiUrl;
    }

    @Override // com.alltrails.greylock.infra.environment.a
    public String getShortName() {
        return shortName;
    }

    @Override // com.alltrails.greylock.infra.environment.a
    public String getWebsiteHost() {
        return websiteHost;
    }

    @Override // com.alltrails.greylock.infra.environment.a
    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public int hashCode() {
        return -1829056410;
    }

    public String toString() {
        return "AlphaMostpaths";
    }
}
