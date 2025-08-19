#!/usr/bin/env python3
"""
Simple test script to verify Crawl4AI MCP server functionality
"""
import asyncio
import sys
import os

# Add the src directory to Python path
sys.path.insert(0, os.path.join(os.path.dirname(__file__), 'mcp-crawl4ai-rag', 'src'))

async def test_crawl4ai_import():
    """Test if we can import the required modules"""
    try:
        import crawl4ai
        print("✓ crawl4ai imported successfully")
        
        from mcp.server.fastmcp import FastMCP
        print("✓ FastMCP imported successfully")
        
        from supabase import Client
        print("✓ Supabase client imported successfully")
        
        # Test basic crawl4ai functionality
        from crawl4ai import AsyncWebCrawler, BrowserConfig
        browser_config = BrowserConfig(headless=True, verbose=False)
        print("✓ Browser config created successfully")
        
        return True
    except ImportError as e:
        print(f"✗ Import failed: {e}")
        return False
    except Exception as e:
        print(f"✗ Unexpected error: {e}")
        return False

async def test_mcp_server():
    """Test if we can initialize the MCP server"""
    try:
        # Import the MCP server module
        import crawl4ai_mcp
        print("✓ MCP server module imported successfully")
        
        # Check if the server is properly configured
        if hasattr(crawl4ai_mcp, 'mcp'):
            print("✓ MCP server instance found")
            return True
        else:
            print("✗ MCP server instance not found")
            return False
    except Exception as e:
        print(f"✗ MCP server test failed: {e}")
        return False

async def main():
    print("=== Crawl4AI MCP Server Test ===")
    
    # Test imports
    print("\n1. Testing imports...")
    import_success = await test_crawl4ai_import()
    
    # Test MCP server
    print("\n2. Testing MCP server...")
    server_success = await test_mcp_server()
    
    # Summary
    print("\n=== Test Summary ===")
    if import_success and server_success:
        print("✓ All tests passed! Crawl4AI MCP server is ready.")
        return 0
    else:
        print("✗ Some tests failed. Check the output above.")
        return 1

if __name__ == "__main__":
    exit_code = asyncio.run(main())
    sys.exit(exit_code)
