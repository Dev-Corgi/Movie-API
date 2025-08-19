import sys
import os

print("=== Crawl4AI MCP Test ===")

# Test 1: Basic imports
try:
    import crawl4ai
    print("PASS: crawl4ai imported")
except ImportError as e:
    print(f"FAIL: crawl4ai import - {e}")

try:
    from mcp.server.fastmcp import FastMCP
    print("PASS: FastMCP imported")
except ImportError as e:
    print(f"FAIL: FastMCP import - {e}")

try:
    from supabase import Client
    print("PASS: Supabase imported")
except ImportError as e:
    print(f"FAIL: Supabase import - {e}")

# Test 2: Check MCP server file
mcp_file = os.path.join("mcp-crawl4ai-rag", "src", "crawl4ai_mcp.py")
if os.path.exists(mcp_file):
    print(f"PASS: MCP server file exists at {mcp_file}")
else:
    print(f"FAIL: MCP server file not found at {mcp_file}")

print("=== Test Complete ===")
