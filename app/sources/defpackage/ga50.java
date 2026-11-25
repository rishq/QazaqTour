package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ga50 {
    public static final g260 d;
    public static final g260 e;
    public final String a;
    public final fa50 b;
    public final fa50 c;

    static {
        fa50 fa50Var = fa50.PUBLIC_API_CALL;
        fa50 fa50Var2 = fa50.PUBLIC_API_CALLBACK;
        ga50 ga50Var = new ga50("tqgt", fa50Var, fa50Var2);
        fa50 fa50Var3 = fa50.DYNAMITE_ENTER;
        ga50 ga50Var2 = new ga50("l.dl", fa50Var, fa50Var3);
        fa50 fa50Var4 = fa50.READ_FROM_DISK_START;
        ga50 ga50Var3 = new ga50("l.rccde", fa50Var3, fa50Var4);
        ga50 ga50Var4 = new ga50("l.rfd", fa50Var4, fa50.READ_FROM_DISK_END);
        fa50 fa50Var5 = fa50.CLIENT_SIGNALS_START;
        ga50 ga50Var5 = new ga50("l.rcc", fa50Var3, fa50Var5);
        fa50 fa50Var6 = fa50.CLIENT_SIGNALS_END;
        ga50 ga50Var6 = new ga50("l.cs", fa50Var5, fa50Var6);
        fa50 fa50Var7 = fa50.SERVICE_CONNECTED;
        ga50 ga50Var7 = new ga50("l.cts", fa50Var6, fa50Var7);
        fa50 fa50Var8 = fa50.GMS_SIGNALS_START;
        fa50 fa50Var9 = fa50.GMS_SIGNALS_END;
        ga50 ga50Var8 = new ga50("l.gs", fa50Var8, fa50Var9);
        fa50 fa50Var10 = fa50.GET_SIGNALS_SDKCORE_START;
        ga50 ga50Var9 = new ga50("l.jse", fa50Var9, fa50Var10);
        fa50 fa50Var11 = fa50.GET_SIGNALS_SDKCORE_END;
        ga50 ga50Var10 = new ga50("l.gs-sdkcore", fa50Var10, fa50Var11);
        ga50 ga50Var11 = new ga50("l.gs-pp", fa50Var11, fa50Var2);
        fa50 fa50Var12 = fa50.RENDERING_START;
        ga50 ga50Var12 = new ga50("l.render", fa50Var12, fa50Var2);
        fa50 fa50Var13 = fa50.RENDERING_WEBVIEW_CREATION_START;
        ga50 ga50Var13 = new ga50("l.render.pre", fa50Var12, fa50Var13);
        fa50 fa50Var14 = fa50.RENDERING_WEBVIEW_CREATION_END;
        ga50 ga50Var14 = new ga50("l.render.wvc", fa50Var13, fa50Var14);
        fa50 fa50Var15 = fa50.RENDERING_AD_COMPONENT_CREATION_END;
        ga50 ga50Var15 = new ga50("l.render.acc", fa50Var14, fa50Var15);
        fa50 fa50Var16 = fa50.RENDERING_CONFIGURE_WEBVIEW_START;
        fa50 fa50Var17 = fa50.RENDERING_CONFIGURE_WEBVIEW_END;
        ga50 ga50Var16 = new ga50("l.render.cfg-wv", fa50Var16, fa50Var17);
        fa50 fa50Var18 = fa50.RENDERING_WEBVIEW_LOAD_HTML_START;
        fa50 fa50Var19 = fa50.RENDERING_WEBVIEW_LOAD_HTML_END;
        d = o160.z(ga50Var, ga50Var2, ga50Var3, ga50Var4, ga50Var5, ga50Var6, ga50Var7, ga50Var8, ga50Var9, ga50Var10, ga50Var11, ga50Var12, ga50Var13, ga50Var14, ga50Var15, ga50Var16, new ga50("l.render.wvlh", fa50Var18, fa50Var19), new ga50("l.render.post", fa50Var19, fa50Var2), new ga50("l.sodv", fa50.SIGNAL_ON_DISK_VALIDATION_START, fa50.SIGNAL_ON_DISK_VALIDATION_END), new ga50("l.sodck", fa50.SIGNAL_ON_DISK_CACHE_KEY_START, fa50.SIGNAL_ON_DISK_CACHE_KEY_END), new ga50("l.sodrar", fa50.SIGNAL_ON_DISK_READ_AND_REMOVE_START, fa50.SIGNAL_ON_DISK_READ_AND_REMOVE_END), new ga50("l.soddc", fa50.SIGNAL_ON_DISK_DECODE_START, fa50.SIGNAL_ON_DISK_DECODE_END));
        ga50 ga50Var17 = new ga50("l.al", fa50Var, fa50Var2);
        ga50 ga50Var18 = new ga50("l.al2", fa50Var3, fa50Var2);
        ga50 ga50Var19 = new ga50("l.dl", fa50Var, fa50Var3);
        ga50 ga50Var20 = new ga50("l.rcc", fa50Var3, fa50Var5);
        ga50 ga50Var21 = new ga50("l.cs", fa50Var5, fa50Var6);
        ga50 ga50Var22 = new ga50("l.cts", fa50Var6, fa50Var7);
        ga50 ga50Var23 = new ga50("l.gs", fa50Var8, fa50Var9);
        fa50 fa50Var20 = fa50.GET_AD_DICTIONARY_SDKCORE_START;
        ga50 ga50Var24 = new ga50("l.jse", fa50Var9, fa50Var20);
        fa50 fa50Var21 = fa50.GET_AD_DICTIONARY_SDKCORE_END;
        ga50 ga50Var25 = new ga50("l.gad-js", fa50Var20, fa50Var21);
        fa50 fa50Var22 = fa50.HTTP_RESPONSE_READY;
        ga50 ga50Var26 = new ga50("l.http", fa50Var21, fa50Var22);
        fa50 fa50Var23 = fa50.NORMALIZATION_AD_RESPONSE_START;
        ga50 ga50Var27 = new ga50("l.jse-nml", fa50Var22, fa50Var23);
        fa50 fa50Var24 = fa50.NORMALIZATION_AD_RESPONSE_END;
        ga50 ga50Var28 = new ga50("l.nml-js", fa50Var23, fa50Var24);
        fa50 fa50Var25 = fa50.BINDER_CALL_START;
        ga50 ga50Var29 = new ga50("l.nml-gmsg", fa50Var24, fa50Var25);
        fa50 fa50Var26 = fa50.SERVER_RESPONSE_PARSE_START;
        e = o160.z(ga50Var17, ga50Var18, ga50Var19, ga50Var20, ga50Var21, ga50Var22, ga50Var23, ga50Var24, ga50Var25, ga50Var26, ga50Var27, ga50Var28, ga50Var29, new ga50("l.binder", fa50Var25, fa50Var26), new ga50("l.sr", fa50Var26, fa50Var12), new ga50("l.render", fa50Var12, fa50Var2), new ga50("l.t2", fa50.RENDERING_ADSTRING_TYPE2_FETCH_START, fa50.RENDERING_ADSTRING_TYPE2_FETCH_END), new ga50("l.render.wvc", fa50Var13, fa50Var14), new ga50("l.render.acc", fa50Var14, fa50Var15), new ga50("l.render.cfg-wv", fa50Var16, fa50Var17), new ga50("l.render.pre", fa50Var12, fa50Var13), new ga50("l.render.post", fa50Var19, fa50Var2), new ga50("l.render.wvlh", fa50Var18, fa50Var19));
    }

    public ga50(String str, fa50 fa50Var, fa50 fa50Var2) {
        this.a = str;
        this.b = fa50Var;
        this.c = fa50Var2;
    }
}
