package Bai05;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.support.RequestContextUtils;

import java.util.Locale;
import java.util.Set;

public class SupportedLocaleChangeInterceptor extends LocaleChangeInterceptor {
    private static final Set<String> SUPPORTED_LANGUAGES = Set.of("en", "ja", "ko");

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws ServletException {
        String lang = request.getParameter(getParamName());

        if (lang != null && !SUPPORTED_LANGUAGES.contains(lang.toLowerCase(Locale.ROOT))) {
            LocaleResolver localeResolver = RequestContextUtils.getLocaleResolver(request);
            if (localeResolver != null) {
                localeResolver.setLocale(request, response, Locale.ENGLISH);
            }
            return true;
        }

        return super.preHandle(request, response, handler);
    }
}



