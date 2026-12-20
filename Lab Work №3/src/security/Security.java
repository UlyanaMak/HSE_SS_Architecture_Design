package security;

import java.util.Set;

public class Security {

    private final AccessChecker accessChecker;

    public Security(AccessChecker accessChecker) {
        this.accessChecker = accessChecker;
    }

    public boolean hasEditAccess(int resultId, String groupCode) {
        return accessChecker.hasEditAccess(resultId, groupCode);
    }

    // Интерфейс проверки прав доступа
    public interface AccessChecker {
        boolean hasEditAccess(int resultId, String groupCode);
    }

    // Проверка прав ответственного ФОИВ
    public static class FoivAccessChecker implements AccessChecker {

        private final Set<String> allowedGroups;

        public FoivAccessChecker(Set<String> allowedGroups) {
            this.allowedGroups = Set.copyOf(allowedGroups);
        }

        @Override
        public boolean hasEditAccess(int resultId, String groupCode) {
            return allowedGroups.contains(groupCode);
        }
    }

    // Проверка прав администратора
    public static class AdminAccessChecker implements AccessChecker {

        @Override
        public boolean hasEditAccess(int resultId, String groupCode) {
            return "ADMIN".equals(groupCode);
        }
    }
}
