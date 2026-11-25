package com.alltrails.alltrails.apiclient;

import android.content.res.Resources;
import com.alltrails.alltrails.R;
import defpackage.far;
import defpackage.kbt;
import defpackage.m6t;
import defpackage.mvg;
import defpackage.nvg;
import defpackage.u;
import defpackage.w1s;
import defpackage.y;
import java.time.ZoneId;
import java.time.zone.ZoneRulesException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/alltrails/alltrails/apiclient/ConfigInformationServiceRequestInterceptor;", "Lnvg;", "Landroid/content/res/Resources;", "resources", "", "appVersion", "osVersion", "Lfar;", "proceedHandlingIOException", "<init>", "(Landroid/content/res/Resources;Ljava/lang/String;Ljava/lang/String;Lfar;)V", "Lmvg;", "chain", "Lkbt;", "intercept", "(Lmvg;)Lkbt;", "Landroid/content/res/Resources;", "Ljava/lang/String;", "Lfar;", "userAgent", "getLanguageLocale", "()Ljava/lang/String;", "languageLocale", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConfigInformationServiceRequestInterceptor implements nvg {
    private static final String TAG = "ConfigInformationServiceRequestInterceptor";
    private static final String X_AT_APP_VERSION = "X-AT-APP-VERSION";
    private static final String X_Language_Locale = "X-Language-Locale";
    private static final String X_Timezone = "X-Timezone";
    private final String appVersion;
    private final far proceedHandlingIOException;
    private final Resources resources;
    private final String userAgent;
    public static final int $stable = 8;

    public ConfigInformationServiceRequestInterceptor(Resources resources, String str, String str2, far farVar) {
        resources.getClass();
        str.getClass();
        str2.getClass();
        farVar.getClass();
        this.resources = resources;
        this.appVersion = str;
        this.proceedHandlingIOException = farVar;
        this.userAgent = u.k("AllTrails/", str, " (Android; ", str2, ")");
    }

    private final String getLanguageLocale() {
        String string = this.resources.getString(R.string.localization_key);
        string.getClass();
        return string;
    }

    @Override // defpackage.nvg
    public kbt intercept(mvg chain) {
        chain.getClass();
        m6t m6tVarB = ((w1s) chain).e.b();
        m6tVarB.a(X_AT_APP_VERSION, this.appVersion);
        m6tVarB.a(X_Language_Locale, getLanguageLocale());
        try {
            String id = ZoneId.systemDefault().getId();
            id.getClass();
            m6tVarB.a(X_Timezone, id);
        } catch (ZoneRulesException e) {
            y.b(TAG, "Time Zone Not Available!", e);
        }
        m6tVarB.a("User-Agent", this.userAgent);
        return far.a(this.proceedHandlingIOException, chain, m6tVarB.b());
    }
}
