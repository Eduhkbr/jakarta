package org.eduhkbr.servidoresapp.jsp;

import org.eduhkbr.servidoresapp.jpa.Produto;
import org.eduhkbr.servidoresapp.jpa.IProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/jsp")
public class ProdutoJspController {

    private final IProdutoService produtoService;

    @Autowired
    public ProdutoJspController(IProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("/produtos")
    public String listarProdutos(Model model) {
        System.out.println("[JSP Controller] Requisicao para listar produtos");

        List<Produto> produtos = produtoService.listarTodos();

        model.addAttribute("produtos", produtos);

        return "produtos";
    }
}

