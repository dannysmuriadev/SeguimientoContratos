-- =============================================================================
-- 68.grant_cursor_mcp_readonly_schemas.sql
-- =============================================================================
-- Usuario MCP (ver .cursor/mcp.json): cursor / cursor @ siente3_bpmv2
--
-- Síntoma: MCP devuelve "permiso denegado al esquema seguimientos|public"
-- aunque information_schema.role_table_grants muestre SELECT en tablas.
-- Causa: en PostgreSQL hace falta USAGE en el esquema además del privilegio en tabla.
--
-- Ejecutar una vez como superusuario (postgres), luego reintentar consultas MCP.
-- =============================================================================

GRANT USAGE ON SCHEMA seguimientos TO cursor;
GRANT USAGE ON SCHEMA public TO cursor;
GRANT USAGE ON SCHEMA planoperativo TO cursor;
GRANT USAGE ON SCHEMA financiera TO cursor;
-- autenticacion: el rol cursor ya suele tener USAGE; idempotente:
GRANT USAGE ON SCHEMA autenticacion TO cursor;
