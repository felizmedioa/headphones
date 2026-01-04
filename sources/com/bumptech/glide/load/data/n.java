package com.bumptech.glide.load.data;

import E0.C0081z;
import T0.e;
import T0.l;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.i;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import x0.C0783a;
import x0.C0786d;

public class n implements e {

    /* renamed from: a  reason: collision with root package name */
    public final C0081z f4219a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4220b;

    /* renamed from: c  reason: collision with root package name */
    public HttpURLConnection f4221c;

    /* renamed from: d  reason: collision with root package name */
    public InputStream f4222d;

    /* renamed from: e  reason: collision with root package name */
    public volatile boolean f4223e;

    public n(C0081z zVar, int i2) {
        this.f4219a = zVar;
        this.f4220b = i2;
    }

    public static int c(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e2) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e2);
            return -1;
        }
    }

    public final Class a() {
        return InputStream.class;
    }

    public final C0783a b() {
        return C0783a.f7580b;
    }

    public void cancel() {
        this.f4223e = true;
    }

    public void cleanup() {
        InputStream inputStream = this.f4222d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f4221c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f4221c = null;
    }

    public final InputStream d(URL url, int i2, URL url2, Map map) {
        if (i2 < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new C0786d("In re-direct loop", -1);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                int i3 = this.f4220b;
                httpURLConnection.setConnectTimeout(i3);
                httpURLConnection.setReadTimeout(i3);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setInstanceFollowRedirects(false);
                this.f4221c = httpURLConnection;
                try {
                    httpURLConnection.connect();
                    this.f4222d = this.f4221c.getInputStream();
                    if (this.f4223e) {
                        return null;
                    }
                    int c3 = c(this.f4221c);
                    int i4 = c3 / 100;
                    if (i4 == 2) {
                        HttpURLConnection httpURLConnection2 = this.f4221c;
                        try {
                            if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                                this.f4222d = new e(httpURLConnection2.getInputStream(), (long) httpURLConnection2.getContentLength());
                            } else {
                                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                                }
                                this.f4222d = httpURLConnection2.getInputStream();
                            }
                            return this.f4222d;
                        } catch (IOException e2) {
                            throw new C0786d("Failed to obtain InputStream", c(httpURLConnection2), e2);
                        }
                    } else if (i4 == 3) {
                        String headerField = this.f4221c.getHeaderField("Location");
                        if (!TextUtils.isEmpty(headerField)) {
                            try {
                                URL url3 = new URL(url, headerField);
                                cleanup();
                                return d(url3, i2 + 1, url, map);
                            } catch (MalformedURLException e3) {
                                throw new C0786d("Bad redirect url: " + headerField, c3, e3);
                            }
                        } else {
                            throw new C0786d("Received empty or null redirect url", c3);
                        }
                    } else if (c3 == -1) {
                        throw new C0786d(c3);
                    } else {
                        try {
                            throw new C0786d(this.f4221c.getResponseMessage(), c3);
                        } catch (IOException e4) {
                            throw new C0786d("Failed to get a response message", c3, e4);
                        }
                    }
                } catch (IOException e5) {
                    throw new C0786d("Failed to connect or obtain data", c(this.f4221c), e5);
                }
            } catch (IOException e6) {
                throw new C0786d("URL.openConnection threw", 0, e6);
            }
        } else {
            throw new C0786d("Too many (> 5) redirects!", -1);
        }
    }

    public void loadData(i iVar, d dVar) {
        C0081z zVar = this.f4219a;
        int i2 = l.f1736b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            dVar.onDataReady(d(zVar.c(), 0, (URL) null, zVar.f894b.a()));
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + l.a(elapsedRealtimeNanos));
            }
        } catch (IOException e2) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e2);
            }
            dVar.onLoadFailed(e2);
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + l.a(elapsedRealtimeNanos));
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + l.a(elapsedRealtimeNanos));
            }
            throw th;
        }
    }
}
